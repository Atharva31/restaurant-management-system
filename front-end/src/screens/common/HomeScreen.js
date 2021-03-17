import { Link } from 'react-router-dom'
import { signin, getstock } from '../../actions/adminActions'
import { useDispatch, useSelector } from 'react-redux'
import image1 from '../common/image1.jpg'
import image2 from '../common/image2.jpg'
import image3 from '../common/image3.jpg'
import Carousel from 'react-bootstrap/Carousel'
const HomeScreen = (props) => {
  const dispatch = useDispatch()
  const loadStock = () => {
    dispatch(getstock())
    // props.history.push('/stocks')
  }
  return (
    <div>
      <div className="float-end">
        New User?{' '}
        <Link onClick={loadStock} to="/stocks">
          stock
        </Link>
      </div>
      {/* <Carousel className="home">
        <Carousel.Item>
          <img className="d-flex w-100" src={image1} alt="First slide" />
        </Carousel.Item>
        <Carousel.Item>
          <img className="d-block w-100" src={image2} alt="Second slide" />
        </Carousel.Item>
        <Carousel.Item>
          <img className="d-block w-100" src={image3} alt="Third slide" />
        </Carousel.Item>
      </Carousel> */}
    </div>
  )
}

export default HomeScreen
